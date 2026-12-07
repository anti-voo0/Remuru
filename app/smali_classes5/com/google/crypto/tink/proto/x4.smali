.class public final Lcom/google/crypto/tink/proto/x4;
.super Lcom/google/crypto/tink/shaded/protobuf/k1;
.source "JwtRsaSsaPkcs1PrivateKey.java"

# interfaces
.implements Lcom/google/crypto/tink/proto/y4;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/crypto/tink/proto/x4$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/crypto/tink/shaded/protobuf/k1<",
        "Lcom/google/crypto/tink/proto/x4;",
        "Lcom/google/crypto/tink/proto/x4$b;",
        ">;",
        "Lcom/google/crypto/tink/proto/y4;"
    }
.end annotation


# static fields
.field public static final CRT_FIELD_NUMBER:I = 0x8

.field private static final DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

.field public static final DP_FIELD_NUMBER:I = 0x6

.field public static final DQ_FIELD_NUMBER:I = 0x7

.field public static final D_FIELD_NUMBER:I = 0x3

.field private static volatile PARSER:Lcom/google/crypto/tink/shaded/protobuf/f3; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/crypto/tink/shaded/protobuf/f3<",
            "Lcom/google/crypto/tink/proto/x4;",
            ">;"
        }
    .end annotation
.end field

.field public static final PUBLIC_KEY_FIELD_NUMBER:I = 0x2

.field public static final P_FIELD_NUMBER:I = 0x4

.field public static final Q_FIELD_NUMBER:I = 0x5

.field public static final VERSION_FIELD_NUMBER:I = 0x1


# instance fields
.field private bitField0_:I

.field private crt_:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private d_:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private dp_:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private dq_:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private p_:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private publicKey_:Lcom/google/crypto/tink/proto/z4;

.field private q_:Lcom/google/crypto/tink/shaded/protobuf/u;

.field private version_:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-direct {v0}, Lcom/google/crypto/tink/proto/x4;-><init>()V

    .line 6
    sput-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 8
    const-class v1, Lcom/google/crypto/tink/proto/x4;

    .line 10
    invoke-static {v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->M9(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/k1;)V

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;-><init>()V

    .line 4
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->d_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 8
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->p_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 10
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->q_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 12
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->dp_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 14
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->dq_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 16
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->crt_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 18
    return-void
.end method

.method public static Aa(Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "input",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->B9(Lcom/google/crypto/tink/shaded/protobuf/k1;Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static Ba(Ljava/nio/ByteBuffer;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->C9(Lcom/google/crypto/tink/shaded/protobuf/k1;Ljava/nio/ByteBuffer;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static Ca(Ljava/nio/ByteBuffer;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "data",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->D9(Lcom/google/crypto/tink/shaded/protobuf/k1;Ljava/nio/ByteBuffer;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static Da([B)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->E9(Lcom/google/crypto/tink/shaded/protobuf/k1;[B)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static Ea([BLcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "data",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->F9(Lcom/google/crypto/tink/shaded/protobuf/k1;[BLcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static Fa()Lcom/google/crypto/tink/shaded/protobuf/f3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/crypto/tink/shaded/protobuf/f3<",
            "Lcom/google/crypto/tink/proto/x4;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->p2()Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private Ga(Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->crt_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    return-void
.end method

.method private Ha(Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->d_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    return-void
.end method

.method private Ia(Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->dp_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    return-void
.end method

.method private Ja(Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->dq_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    return-void
.end method

.method private Ka(Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->p_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    return-void
.end method

.method private La(Lcom/google/crypto/tink/proto/z4;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 6
    iget p1, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 8
    or-int/lit8 p1, p1, 0x1

    .line 10
    iput p1, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 12
    return-void
.end method

.method private Ma(Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->q_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 6
    return-void
.end method

.method private Na(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/crypto/tink/proto/x4;->version_:I

    .line 3
    return-void
.end method

.method static synthetic P9()Lcom/google/crypto/tink/proto/x4;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    return-object v0
.end method

.method static Q9(Lcom/google/crypto/tink/proto/x4;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/google/crypto/tink/proto/x4;->version_:I

    .line 3
    return-void
.end method

.method static synthetic R9(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->Ma(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    return-void
.end method

.method static synthetic S9(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->na()V

    .line 4
    return-void
.end method

.method static synthetic T9(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->Ia(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    return-void
.end method

.method static synthetic U9(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->ja()V

    .line 4
    return-void
.end method

.method static synthetic V9(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->Ja(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    return-void
.end method

.method static synthetic W9(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->ka()V

    .line 4
    return-void
.end method

.method static synthetic X9(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->Ga(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    return-void
.end method

.method static synthetic Y9(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->ha()V

    .line 4
    return-void
.end method

.method static Z9(Lcom/google/crypto/tink/proto/x4;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/crypto/tink/proto/x4;->version_:I

    .line 4
    return-void
.end method

.method static synthetic aa(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/proto/z4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->La(Lcom/google/crypto/tink/proto/z4;)V

    .line 4
    return-void
.end method

.method static synthetic ba(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/proto/z4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->qa(Lcom/google/crypto/tink/proto/z4;)V

    .line 4
    return-void
.end method

.method static synthetic ca(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->ma()V

    .line 4
    return-void
.end method

.method static synthetic da(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->Ha(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    return-void
.end method

.method static synthetic ea(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->ia()V

    .line 4
    return-void
.end method

.method static synthetic fa(Lcom/google/crypto/tink/proto/x4;Lcom/google/crypto/tink/shaded/protobuf/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/google/crypto/tink/proto/x4;->Ka(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 4
    return-void
.end method

.method static synthetic ga(Lcom/google/crypto/tink/proto/x4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/proto/x4;->la()V

    .line 4
    return-void
.end method

.method private ha()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/proto/x4;->crt_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->crt_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-void
.end method

.method private ia()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/proto/x4;->d_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->d_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-void
.end method

.method private ja()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/proto/x4;->dp_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->dp_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-void
.end method

.method private ka()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/proto/x4;->dq_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->dq_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-void
.end method

.method private la()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/proto/x4;->p_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->p_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-void
.end method

.method private ma()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 4
    iget v0, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 6
    and-int/lit8 v0, v0, -0x2

    .line 8
    iput v0, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 10
    return-void
.end method

.method private na()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    iget-object v0, v0, Lcom/google/crypto/tink/proto/x4;->q_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 5
    iput-object v0, p0, Lcom/google/crypto/tink/proto/x4;->q_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 7
    return-void
.end method

.method private oa()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/crypto/tink/proto/x4;->version_:I

    .line 4
    return-void
.end method

.method public static pa()Lcom/google/crypto/tink/proto/x4;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    return-object v0
.end method

.method private qa(Lcom/google/crypto/tink/proto/z4;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {}, Lcom/google/crypto/tink/proto/z4;->ha()Lcom/google/crypto/tink/proto/z4;

    .line 11
    move-result-object v1

    .line 12
    if-eq v0, v1, :cond_0

    .line 14
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 16
    invoke-static {v0}, Lcom/google/crypto/tink/proto/z4;->ka(Lcom/google/crypto/tink/proto/z4;)Lcom/google/crypto/tink/proto/z4$b;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->l9(Lcom/google/crypto/tink/shaded/protobuf/k1;)Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 23
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->d9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/google/crypto/tink/proto/z4;

    .line 29
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput-object p1, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 34
    :goto_0
    iget p1, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 36
    or-int/lit8 p1, p1, 0x1

    .line 38
    iput p1, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 40
    return-void
.end method

.method public static ra()Lcom/google/crypto/tink/proto/x4$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->K8()Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/crypto/tink/proto/x4$b;

    .line 9
    return-object v0
.end method

.method public static sa(Lcom/google/crypto/tink/proto/x4;)Lcom/google/crypto/tink/proto/x4$b;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "prototype"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->L8(Lcom/google/crypto/tink/shaded/protobuf/k1;)Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4$b;

    .line 9
    return-object p0
.end method

.method public static ta(Ljava/io/InputStream;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "input"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->u9(Lcom/google/crypto/tink/shaded/protobuf/k1;Ljava/io/InputStream;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static ua(Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "input",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->v9(Lcom/google/crypto/tink/shaded/protobuf/k1;Ljava/io/InputStream;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static va(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "data"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->w9(Lcom/google/crypto/tink/shaded/protobuf/k1;Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static wa(Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "data",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->x9(Lcom/google/crypto/tink/shaded/protobuf/k1;Lcom/google/crypto/tink/shaded/protobuf/u;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static xa(Lcom/google/crypto/tink/shaded/protobuf/z;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "input"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->y9(Lcom/google/crypto/tink/shaded/protobuf/k1;Lcom/google/crypto/tink/shaded/protobuf/z;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static ya(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "input",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->z9(Lcom/google/crypto/tink/shaded/protobuf/k1;Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method

.method public static za(Ljava/io/InputStream;)Lcom/google/crypto/tink/proto/x4;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "input"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 3
    invoke-static {v0, p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->A9(Lcom/google/crypto/tink/shaded/protobuf/k1;Ljava/io/InputStream;)Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/google/crypto/tink/proto/x4;

    .line 9
    return-object p0
.end method


# virtual methods
.method public L()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->d_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    return-object v0
.end method

.method public bridge synthetic N1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->p9()Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected final O8(Lcom/google/crypto/tink/shaded/protobuf/k1$i;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "method",
            "arg0",
            "arg1"
        }
    .end annotation

    .prologue
    .line 1
    sget-object p2, Lcom/google/crypto/tink/proto/x4$a;->a:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p1

    .line 7
    aget p1, p2, p1

    .line 9
    const/4 p2, 0x0

    .line 10
    packed-switch p1, :pswitch_data_0

    .line 13
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 18
    throw p1

    .line 19
    :pswitch_0
    return-object p2

    .line 20
    :pswitch_1
    const/4 p1, 0x1

    .line 21
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :pswitch_2
    sget-object p1, Lcom/google/crypto/tink/proto/x4;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 28
    if-nez p1, :cond_1

    .line 30
    const-class p2, Lcom/google/crypto/tink/proto/x4;

    .line 32
    monitor-enter p2

    .line 33
    :try_start_0
    sget-object p1, Lcom/google/crypto/tink/proto/x4;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 35
    if-nez p1, :cond_0

    .line 37
    new-instance p1, Lcom/google/crypto/tink/shaded/protobuf/k1$c;

    .line 39
    sget-object p3, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 41
    invoke-direct {p1, p3}, Lcom/google/crypto/tink/shaded/protobuf/k1$c;-><init>(Lcom/google/crypto/tink/shaded/protobuf/k1;)V

    .line 44
    sput-object p1, Lcom/google/crypto/tink/proto/x4;->PARSER:Lcom/google/crypto/tink/shaded/protobuf/f3;

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    move-object p1, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    :goto_0
    monitor-exit p2

    .line 51
    return-object p1

    .line 52
    :goto_1
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p1

    .line 54
    :cond_1
    return-object p1

    .line 55
    :pswitch_3
    sget-object p1, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 57
    return-object p1

    .line 58
    :pswitch_4
    const-string v0, "bitField0_"

    .line 60
    const-string v1, "version_"

    .line 62
    const-string v2, "publicKey_"

    .line 64
    const-string v3, "d_"

    .line 66
    const-string v4, "p_"

    .line 68
    const-string v5, "q_"

    .line 70
    const-string v6, "dp_"

    .line 72
    const-string v7, "dq_"

    .line 74
    const-string v8, "crt_"

    .line 76
    filled-new-array/range {v0 .. v8}, [Ljava/lang/Object;

    .line 79
    move-result-object p1

    .line 80
    const-string p2, "\u0000\u0008\u0000\u0001\u0001\u0008\u0008\u0000\u0000\u0000\u0001\u000b\u0002\u1009\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\u0008\n"

    .line 82
    sget-object p3, Lcom/google/crypto/tink/proto/x4;->DEFAULT_INSTANCE:Lcom/google/crypto/tink/proto/x4;

    .line 84
    invoke-static {p3, p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/k1;->q9(Lcom/google/crypto/tink/shaded/protobuf/o2;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :pswitch_5
    new-instance p1, Lcom/google/crypto/tink/proto/x4$b;

    .line 91
    invoke-direct {p1, p2}, Lcom/google/crypto/tink/proto/x4$b;-><init>(Lcom/google/crypto/tink/proto/x4$a;)V

    .line 94
    return-object p1

    .line 95
    :pswitch_6
    new-instance p1, Lcom/google/crypto/tink/proto/x4;

    .line 97
    invoke-direct {p1}, Lcom/google/crypto/tink/proto/x4;-><init>()V

    .line 100
    return-object p1

    .line 10
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public S()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->crt_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    return-object v0
.end method

.method public T()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->dp_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    return-object v0
.end method

.method public bridge synthetic U0()Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->X8()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public V()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->dq_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    return-object v0
.end method

.method public Z()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->p_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    return-object v0
.end method

.method public a0()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->q_:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 3
    return-object v0
.end method

.method public getVersion()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/proto/x4;->version_:I

    .line 3
    return v0
.end method

.method public h()Lcom/google/crypto/tink/proto/z4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/proto/x4;->publicKey_:Lcom/google/crypto/tink/proto/z4;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/crypto/tink/proto/z4;->ha()Lcom/google/crypto/tink/proto/z4;

    .line 8
    move-result-object v0

    .line 9
    :cond_0
    return-object v0
.end method

.method public m()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/proto/x4;->bitField0_:I

    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public bridge synthetic u1()Lcom/google/crypto/tink/shaded/protobuf/o2$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/k1;->O9()Lcom/google/crypto/tink/shaded/protobuf/k1$b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
