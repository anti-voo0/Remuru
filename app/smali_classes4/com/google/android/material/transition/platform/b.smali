.class Lcom/google/android/material/transition/platform/b;
.super Ljava/lang/Object;
.source "FadeModeEvaluators.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x15
.end annotation


# static fields
.field private static final a:Lcom/google/android/material/transition/platform/a;

.field private static final b:Lcom/google/android/material/transition/platform/a;

.field private static final c:Lcom/google/android/material/transition/platform/a;

.field private static final d:Lcom/google/android/material/transition/platform/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/material/transition/platform/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/google/android/material/transition/platform/b;->a:Lcom/google/android/material/transition/platform/a;

    .line 8
    new-instance v0, Lcom/google/android/material/transition/platform/b$b;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Lcom/google/android/material/transition/platform/b;->b:Lcom/google/android/material/transition/platform/a;

    .line 15
    new-instance v0, Lcom/google/android/material/transition/platform/b$c;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    sput-object v0, Lcom/google/android/material/transition/platform/b;->c:Lcom/google/android/material/transition/platform/a;

    .line 22
    new-instance v0, Lcom/google/android/material/transition/platform/b$d;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    sput-object v0, Lcom/google/android/material/transition/platform/b;->d:Lcom/google/android/material/transition/platform/a;

    .line 29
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

.method static a(IZ)Lcom/google/android/material/transition/platform/a;
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_4

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_2

    .line 6
    const/4 p1, 0x2

    .line 7
    if-eq p0, p1, :cond_1

    .line 9
    const/4 p1, 0x3

    .line 10
    if-ne p0, p1, :cond_0

    .line 12
    sget-object p0, Lcom/google/android/material/transition/platform/b;->d:Lcom/google/android/material/transition/platform/a;

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    const-string v0, "Invalid fade mode: "

    .line 19
    invoke-static {v0, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p1

    .line 27
    :cond_1
    sget-object p0, Lcom/google/android/material/transition/platform/b;->c:Lcom/google/android/material/transition/platform/a;

    .line 29
    return-object p0

    .line 30
    :cond_2
    if-eqz p1, :cond_3

    .line 32
    sget-object p0, Lcom/google/android/material/transition/platform/b;->b:Lcom/google/android/material/transition/platform/a;

    .line 34
    return-object p0

    .line 35
    :cond_3
    sget-object p0, Lcom/google/android/material/transition/platform/b;->a:Lcom/google/android/material/transition/platform/a;

    .line 37
    return-object p0

    .line 38
    :cond_4
    if-eqz p1, :cond_5

    .line 40
    sget-object p0, Lcom/google/android/material/transition/platform/b;->a:Lcom/google/android/material/transition/platform/a;

    .line 42
    return-object p0

    .line 43
    :cond_5
    sget-object p0, Lcom/google/android/material/transition/platform/b;->b:Lcom/google/android/material/transition/platform/a;

    .line 45
    return-object p0
.end method
