.class public final Lcom/google/firebase/sessions/d0;
.super Ljava/lang/Object;
.source "SessionEvents.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008JO\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0008\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f2\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001a\u0010 \u001a\u00020\u001b8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lcom/google/firebase/sessions/d0;",
        "",
        "<init>",
        "()V",
        "Lcom/google/firebase/sessions/api/b;",
        "subscriber",
        "Lcom/google/firebase/sessions/e;",
        "e",
        "(Lcom/google/firebase/sessions/api/b;)Lcom/google/firebase/sessions/e;",
        "Lcom/google/firebase/g;",
        "firebaseApp",
        "Lcom/google/firebase/sessions/b0;",
        "sessionDetails",
        "Lcom/google/firebase/sessions/settings/f;",
        "sessionsSettings",
        "",
        "Lcom/google/firebase/sessions/api/b$a;",
        "subscribers",
        "",
        "firebaseInstallationId",
        "firebaseAuthenticationToken",
        "Lcom/google/firebase/sessions/c0;",
        "a",
        "(Lcom/google/firebase/g;Lcom/google/firebase/sessions/b0;Lcom/google/firebase/sessions/settings/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/sessions/c0;",
        "Lcom/google/firebase/sessions/b;",
        "c",
        "(Lcom/google/firebase/g;)Lcom/google/firebase/sessions/b;",
        "Lcom/google/firebase/encoders/a;",
        "b",
        "Lcom/google/firebase/encoders/a;",
        "d",
        "()Lcom/google/firebase/encoders/a;",
        "SESSION_EVENT_ENCODER",
        "com.google.firebase-firebase-sessions"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Lcom/google/firebase/sessions/d0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lcom/google/firebase/encoders/a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/sessions/d0;

    .line 3
    invoke-direct {v0}, Lcom/google/firebase/sessions/d0;-><init>()V

    .line 6
    sput-object v0, Lcom/google/firebase/sessions/d0;->a:Lcom/google/firebase/sessions/d0;

    .line 8
    new-instance v0, Lcom/google/firebase/encoders/json/e;

    .line 10
    invoke-direct {v0}, Lcom/google/firebase/encoders/json/e;-><init>()V

    .line 13
    sget-object v1, Lcom/google/firebase/sessions/c;->b:Ln6/a;

    .line 15
    invoke-interface {v1, v0}, Ln6/a;->a(Ln6/b;)V

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Lcom/google/firebase/encoders/json/e;->l(Z)Lcom/google/firebase/encoders/json/e;

    .line 22
    invoke-virtual {v0}, Lcom/google/firebase/encoders/json/e;->j()Lcom/google/firebase/encoders/a;

    .line 25
    move-result-object v0

    .line 26
    sput-object v0, Lcom/google/firebase/sessions/d0;->b:Lcom/google/firebase/encoders/a;

    .line 28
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

.method public static synthetic b(Lcom/google/firebase/sessions/d0;Lcom/google/firebase/g;Lcom/google/firebase/sessions/b0;Lcom/google/firebase/sessions/settings/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/google/firebase/sessions/c0;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x8

    .line 3
    if-eqz p8, :cond_0

    .line 5
    invoke-static {}, Lkotlin/collections/MapsKt;->z()Ljava/util/Map;

    .line 8
    move-result-object p4

    .line 9
    :cond_0
    move-object v4, p4

    .line 10
    and-int/lit8 p4, p7, 0x10

    .line 12
    const-string p8, ""

    .line 14
    if-eqz p4, :cond_1

    .line 16
    move-object v5, p8

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    move-object v5, p5

    .line 19
    :goto_0
    and-int/lit8 p4, p7, 0x20

    .line 21
    if-eqz p4, :cond_2

    .line 23
    move-object v6, p8

    .line 24
    :goto_1
    move-object v0, p0

    .line 25
    move-object v1, p1

    .line 26
    move-object v2, p2

    .line 27
    move-object v3, p3

    .line 28
    goto :goto_2

    .line 29
    :cond_2
    move-object v6, p6

    .line 30
    goto :goto_1

    .line 31
    :goto_2
    invoke-virtual/range {v0 .. v6}, Lcom/google/firebase/sessions/d0;->a(Lcom/google/firebase/g;Lcom/google/firebase/sessions/b0;Lcom/google/firebase/sessions/settings/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/sessions/c0;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method private final e(Lcom/google/firebase/sessions/api/b;)Lcom/google/firebase/sessions/e;
    .locals 0

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lcom/google/firebase/sessions/e;->COLLECTION_SDK_NOT_INSTALLED:Lcom/google/firebase/sessions/e;

    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-interface {p1}, Lcom/google/firebase/sessions/api/b;->a()Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_1

    .line 12
    sget-object p1, Lcom/google/firebase/sessions/e;->COLLECTION_ENABLED:Lcom/google/firebase/sessions/e;

    .line 14
    return-object p1

    .line 15
    :cond_1
    sget-object p1, Lcom/google/firebase/sessions/e;->COLLECTION_DISABLED:Lcom/google/firebase/sessions/e;

    .line 17
    return-object p1
.end method


# virtual methods
.method public final a(Lcom/google/firebase/g;Lcom/google/firebase/sessions/b0;Lcom/google/firebase/sessions/settings/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/sessions/c0;
    .locals 16
    .param p1    # Lcom/google/firebase/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/sessions/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/google/firebase/sessions/settings/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/util/Map;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/g;",
            "Lcom/google/firebase/sessions/b0;",
            "Lcom/google/firebase/sessions/settings/f;",
            "Ljava/util/Map<",
            "Lcom/google/firebase/sessions/api/b$a;",
            "+",
            "Lcom/google/firebase/sessions/api/b;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/firebase/sessions/c0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p4

    .line 5
    const-string v2, "firebaseApp"

    .line 7
    move-object/from16 v3, p1

    .line 9
    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string v2, "sessionDetails"

    .line 14
    move-object/from16 v4, p2

    .line 16
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    const-string v2, "sessionsSettings"

    .line 21
    move-object/from16 v5, p3

    .line 23
    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    const-string v2, "subscribers"

    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    const-string v2, "firebaseInstallationId"

    .line 33
    move-object/from16 v11, p5

    .line 35
    invoke-static {v11, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    const-string v2, "firebaseAuthenticationToken"

    .line 40
    move-object/from16 v12, p6

    .line 42
    invoke-static {v12, v2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    new-instance v2, Lcom/google/firebase/sessions/c0;

    .line 47
    sget-object v13, Lcom/google/firebase/sessions/j;->SESSION_START:Lcom/google/firebase/sessions/j;

    .line 49
    new-instance v4, Lcom/google/firebase/sessions/h0;

    .line 51
    invoke-virtual/range {p2 .. p2}, Lcom/google/firebase/sessions/b0;->h()Ljava/lang/String;

    .line 54
    move-result-object v5

    .line 55
    invoke-virtual/range {p2 .. p2}, Lcom/google/firebase/sessions/b0;->g()Ljava/lang/String;

    .line 58
    move-result-object v6

    .line 59
    invoke-virtual/range {p2 .. p2}, Lcom/google/firebase/sessions/b0;->i()I

    .line 62
    move-result v7

    .line 63
    invoke-virtual/range {p2 .. p2}, Lcom/google/firebase/sessions/b0;->j()J

    .line 66
    move-result-wide v8

    .line 67
    new-instance v10, Lcom/google/firebase/sessions/f;

    .line 69
    sget-object v14, Lcom/google/firebase/sessions/api/b$a;->PERFORMANCE:Lcom/google/firebase/sessions/api/b$a;

    .line 71
    invoke-interface {v1, v14}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    move-result-object v14

    .line 75
    check-cast v14, Lcom/google/firebase/sessions/api/b;

    .line 77
    invoke-direct {v0, v14}, Lcom/google/firebase/sessions/d0;->e(Lcom/google/firebase/sessions/api/b;)Lcom/google/firebase/sessions/e;

    .line 80
    move-result-object v14

    .line 81
    sget-object v15, Lcom/google/firebase/sessions/api/b$a;->CRASHLYTICS:Lcom/google/firebase/sessions/api/b$a;

    .line 83
    invoke-interface {v1, v15}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lcom/google/firebase/sessions/api/b;

    .line 89
    invoke-direct {v0, v1}, Lcom/google/firebase/sessions/d0;->e(Lcom/google/firebase/sessions/api/b;)Lcom/google/firebase/sessions/e;

    .line 92
    move-result-object v1

    .line 93
    move-object v15, v4

    .line 94
    invoke-virtual/range {p3 .. p3}, Lcom/google/firebase/sessions/settings/f;->b()D

    .line 97
    move-result-wide v3

    .line 98
    invoke-direct {v10, v14, v1, v3, v4}, Lcom/google/firebase/sessions/f;-><init>(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)V

    .line 101
    move-object v4, v15

    .line 102
    invoke-direct/range {v4 .. v12}, Lcom/google/firebase/sessions/h0;-><init>(Ljava/lang/String;Ljava/lang/String;IJLcom/google/firebase/sessions/f;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    invoke-virtual/range {p0 .. p1}, Lcom/google/firebase/sessions/d0;->c(Lcom/google/firebase/g;)Lcom/google/firebase/sessions/b;

    .line 108
    move-result-object v1

    .line 109
    invoke-direct {v2, v13, v15, v1}, Lcom/google/firebase/sessions/c0;-><init>(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)V

    .line 112
    return-object v2
.end method

.method public final c(Lcom/google/firebase/g;)Lcom/google/firebase/sessions/b;
    .locals 14
    .param p1    # Lcom/google/firebase/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "firebaseApp"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lcom/google/firebase/g;->n()Landroid/content/Context;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "firebaseApp.applicationContext"

    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 22
    move-result-object v0

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {v0, v3, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 27
    move-result-object v0

    .line 28
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    const/16 v4, 0x1c

    .line 32
    if-lt v2, v4, :cond_0

    .line 34
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/a;->a(Landroid/content/pm/PackageInfo;)J

    .line 37
    move-result-wide v4

    .line 38
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 41
    move-result-object v2

    .line 42
    :goto_0
    move-object v5, v2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    iget v2, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 46
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 49
    move-result-object v2

    .line 50
    goto :goto_0

    .line 51
    :goto_1
    new-instance v9, Lcom/google/firebase/sessions/b;

    .line 53
    invoke-virtual {p1}, Lcom/google/firebase/g;->s()Lcom/google/firebase/p;

    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Lcom/google/firebase/p;->j()Ljava/lang/String;

    .line 60
    move-result-object v10

    .line 61
    const-string v2, "firebaseApp.options.applicationId"

    .line 63
    invoke-static {v10, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    sget-object v11, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 68
    const-string v2, "MODEL"

    .line 70
    invoke-static {v11, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    move-object v12, v10

    .line 74
    sget-object v10, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 76
    const-string v2, "RELEASE"

    .line 78
    invoke-static {v10, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    move-object v13, v11

    .line 82
    sget-object v11, Lcom/google/firebase/sessions/u;->LOG_ENVIRONMENT_PROD:Lcom/google/firebase/sessions/u;

    .line 84
    new-instance v2, Lcom/google/firebase/sessions/a;

    .line 86
    const-string v4, "packageName"

    .line 88
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 93
    if-nez v0, :cond_1

    .line 95
    move-object v4, v5

    .line 96
    goto :goto_2

    .line 97
    :cond_1
    move-object v4, v0

    .line 98
    :goto_2
    sget-object v6, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 100
    const-string v0, "MANUFACTURER"

    .line 102
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    sget-object v0, Lcom/google/firebase/sessions/w;->a:Lcom/google/firebase/sessions/w;

    .line 107
    invoke-virtual {p1}, Lcom/google/firebase/g;->n()Landroid/content/Context;

    .line 110
    move-result-object v7

    .line 111
    invoke-static {v7, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    invoke-virtual {v0, v7}, Lcom/google/firebase/sessions/w;->d(Landroid/content/Context;)Lcom/google/firebase/sessions/v;

    .line 117
    move-result-object v7

    .line 118
    invoke-virtual {p1}, Lcom/google/firebase/g;->n()Landroid/content/Context;

    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    invoke-virtual {v0, p1}, Lcom/google/firebase/sessions/w;->c(Landroid/content/Context;)Ljava/util/List;

    .line 128
    move-result-object v8

    .line 129
    invoke-direct/range {v2 .. v8}, Lcom/google/firebase/sessions/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/v;Ljava/util/List;)V

    .line 132
    move-object v6, v9

    .line 133
    const-string v9, "2.0.3"

    .line 135
    move-object v7, v12

    .line 136
    move-object v8, v13

    .line 137
    move-object v12, v2

    .line 138
    invoke-direct/range {v6 .. v12}, Lcom/google/firebase/sessions/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/sessions/u;Lcom/google/firebase/sessions/a;)V

    .line 141
    return-object v6
.end method

.method public final d()Lcom/google/firebase/encoders/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/google/firebase/sessions/d0;->b:Lcom/google/firebase/encoders/a;

    .line 3
    return-object v0
.end method
