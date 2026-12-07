.class public final Lcom/google/firebase/messaging/e$d;
.super Ljava/lang/Object;
.source "Constants.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/messaging/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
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

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;

.field public static final n:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field public static final p:Ljava/lang/String;

.field public static final q:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "google."

    sput-object v0, Lcom/google/firebase/messaging/e$d;->a:Ljava/lang/String;

    const-string v0, "from"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->b:Ljava/lang/String;

    const-string v0, "rawData"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->c:Ljava/lang/String;

    const-string v0, "message_type"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->d:Ljava/lang/String;

    const-string v0, "collapse_key"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->e:Ljava/lang/String;

    const-string v0, "message_id"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->f:Ljava/lang/String;

    const-string v0, "google.to"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->g:Ljava/lang/String;

    const-string v0, "google.message_id"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->h:Ljava/lang/String;

    const-string v0, "google.ttl"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->i:Ljava/lang/String;

    const-string v0, "google.sent_time"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->j:Ljava/lang/String;

    const-string v0, "google.original_priority"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->k:Ljava/lang/String;

    const-string v0, "google.delivered_priority"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->l:Ljava/lang/String;

    const-string v0, "google.priority"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->m:Ljava/lang/String;

    const-string v0, "google.priority_reduced"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->n:Ljava/lang/String;

    const-string v0, "google.product_id"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->o:Ljava/lang/String;

    const-string v0, "google.c."

    sput-object v0, Lcom/google/firebase/messaging/e$d;->p:Ljava/lang/String;

    const-string v0, "google.c.sender.id"

    sput-object v0, Lcom/google/firebase/messaging/e$d;->q:Ljava/lang/String;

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

.method public static a(Landroid/os/Bundle;)Landroidx/collection/a;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Bundle;",
            ")",
            "Landroidx/collection/a<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/collection/a;

    .line 3
    invoke-direct {v0}, Landroidx/collection/a;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object v1

    .line 14
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_1

    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Ljava/lang/String;

    .line 26
    invoke-virtual {p0, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    instance-of v4, v3, Ljava/lang/String;

    .line 32
    if-eqz v4, :cond_0

    .line 34
    check-cast v3, Ljava/lang/String;

    .line 36
    const-string v4, "google."

    .line 38
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 41
    move-result v4

    .line 42
    if-nez v4, :cond_0

    .line 44
    const-string v4, "gcm."

    .line 46
    invoke-virtual {v2, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_0

    .line 52
    const-string v4, "from"

    .line 54
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result v4

    .line 58
    if-nez v4, :cond_0

    .line 60
    const-string v4, "message_type"

    .line 62
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_0

    .line 68
    const-string v4, "collapse_key"

    .line 70
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_0

    .line 76
    invoke-virtual {v0, v2, v3}, Landroidx/collection/o3;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    goto :goto_0

    .line 80
    :cond_1
    return-object v0
.end method
