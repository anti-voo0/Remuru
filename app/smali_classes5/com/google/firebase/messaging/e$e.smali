.class public final Lcom/google/firebase/messaging/e$e;
.super Ljava/lang/Object;
.source "Constants.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/messaging/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Ljava/lang/String;

.field public static final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "gcm"

    sput-object v0, Lcom/google/firebase/messaging/e$e;->a:Ljava/lang/String;

    const-string v0, "deleted_messages"

    sput-object v0, Lcom/google/firebase/messaging/e$e;->b:Ljava/lang/String;

    const-string v0, "send_event"

    sput-object v0, Lcom/google/firebase/messaging/e$e;->c:Ljava/lang/String;

    const-string v0, "send_error"

    sput-object v0, Lcom/google/firebase/messaging/e$e;->d:Ljava/lang/String;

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
