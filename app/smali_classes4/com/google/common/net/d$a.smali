.class public final Lcom/google/common/net/d$a;
.super Ljava/lang/Object;
.source "HttpHeaders.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/net/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:Ljava/lang/String;

.field public static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "no-referrer"

    sput-object v0, Lcom/google/common/net/d$a;->a:Ljava/lang/String;

    const-string v0, "no-referrer-when-downgrade"

    sput-object v0, Lcom/google/common/net/d$a;->b:Ljava/lang/String;

    const-string v0, "same-origin"

    sput-object v0, Lcom/google/common/net/d$a;->c:Ljava/lang/String;

    const-string v0, "origin"

    sput-object v0, Lcom/google/common/net/d$a;->d:Ljava/lang/String;

    const-string v0, "strict-origin"

    sput-object v0, Lcom/google/common/net/d$a;->e:Ljava/lang/String;

    const-string v0, "origin-when-cross-origin"

    sput-object v0, Lcom/google/common/net/d$a;->f:Ljava/lang/String;

    const-string v0, "strict-origin-when-cross-origin"

    sput-object v0, Lcom/google/common/net/d$a;->g:Ljava/lang/String;

    const-string v0, "unsafe-url"

    sput-object v0, Lcom/google/common/net/d$a;->h:Ljava/lang/String;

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
