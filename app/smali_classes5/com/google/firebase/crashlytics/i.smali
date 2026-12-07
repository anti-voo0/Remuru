.class public Lcom/google/firebase/crashlytics/i;
.super Ljava/lang/Object;
.source "FirebaseCrashlytics.java"


# static fields
.field static final b:Ljava/lang/String;

.field static final c:Ljava/lang/String;

.field static final d:I = 0x1f4


# instance fields
.field final a:Lcom/google/firebase/crashlytics/internal/common/t;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "clx"

    sput-object v0, Lcom/google/firebase/crashlytics/i;->b:Ljava/lang/String;

    const-string v0, "crash"

    sput-object v0, Lcom/google/firebase/crashlytics/i;->c:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Lcom/google/firebase/crashlytics/internal/common/t;)V
    .locals 0
    .param p1    # Lcom/google/firebase/crashlytics/internal/common/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 6
    return-void
.end method

.method public static d()Lcom/google/firebase/crashlytics/i;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/g;->p()Lcom/google/firebase/g;

    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/google/firebase/crashlytics/i;

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/firebase/g;->l(Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/google/firebase/crashlytics/i;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/NullPointerException;

    .line 18
    const-string v1, "FirebaseCrashlytics component is not present."

    .line 20
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0
.end method

.method static e(Lcom/google/firebase/g;Lcom/google/firebase/installations/k;Lr6/a;Lr6/a;Lr6/a;)Lcom/google/firebase/crashlytics/i;
    .locals 15
    .param p0    # Lcom/google/firebase/g;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Lcom/google/firebase/installations/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lr6/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lr6/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lr6/a;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/g;",
            "Lcom/google/firebase/installations/k;",
            "Lr6/a<",
            "Lcom/google/firebase/crashlytics/internal/a;",
            ">;",
            "Lr6/a<",
            "Lcom/google/firebase/analytics/connector/a;",
            ">;",
            "Lr6/a<",
            "Lb7/a;",
            ">;)",
            "Lcom/google/firebase/crashlytics/i;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/g;->n()Landroid/content/Context;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 15
    const-string v4, "Initializing Firebase Crashlytics 19.0.3 for "

    .line 17
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Lcom/google/firebase/crashlytics/internal/g;->g(Ljava/lang/String;)V

    .line 30
    new-instance v11, Lcom/google/firebase/crashlytics/internal/persistence/g;

    .line 32
    invoke-direct {v11, v0}, Lcom/google/firebase/crashlytics/internal/persistence/g;-><init>(Landroid/content/Context;)V

    .line 35
    new-instance v7, Lcom/google/firebase/crashlytics/internal/common/a0;

    .line 37
    invoke-direct {v7, p0}, Lcom/google/firebase/crashlytics/internal/common/a0;-><init>(Lcom/google/firebase/g;)V

    .line 40
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/f0;

    .line 42
    move-object/from16 v3, p1

    .line 44
    invoke-direct {v2, v0, v1, v3, v7}, Lcom/google/firebase/crashlytics/internal/common/f0;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/google/firebase/installations/k;Lcom/google/firebase/crashlytics/internal/common/a0;)V

    .line 47
    new-instance v1, Lcom/google/firebase/crashlytics/internal/d;

    .line 49
    move-object/from16 v3, p2

    .line 51
    invoke-direct {v1, v3}, Lcom/google/firebase/crashlytics/internal/d;-><init>(Lr6/a;)V

    .line 54
    new-instance v3, Lcom/google/firebase/crashlytics/d;

    .line 56
    move-object/from16 v4, p3

    .line 58
    invoke-direct {v3, v4}, Lcom/google/firebase/crashlytics/d;-><init>(Lr6/a;)V

    .line 61
    const-string v4, "Crashlytics Exception Handler"

    .line 63
    invoke-static {v4}, Lcom/google/firebase/crashlytics/internal/common/c0;->c(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;

    .line 66
    move-result-object v12

    .line 67
    new-instance v13, Lcom/google/firebase/crashlytics/internal/common/o;

    .line 69
    invoke-direct {v13, v7, v11}, Lcom/google/firebase/crashlytics/internal/common/o;-><init>(Lcom/google/firebase/crashlytics/internal/common/a0;Lcom/google/firebase/crashlytics/internal/persistence/g;)V

    .line 72
    invoke-static {v13}, Lcom/google/firebase/sessions/api/a;->e(Lcom/google/firebase/sessions/api/b;)V

    .line 75
    new-instance v14, Lcom/google/firebase/crashlytics/internal/l;

    .line 77
    move-object/from16 v4, p4

    .line 79
    invoke-direct {v14, v4}, Lcom/google/firebase/crashlytics/internal/l;-><init>(Lr6/a;)V

    .line 82
    new-instance v4, Lcom/google/firebase/crashlytics/internal/common/t;

    .line 84
    new-instance v9, Lcom/google/firebase/crashlytics/a;

    .line 86
    invoke-direct {v9, v3}, Lcom/google/firebase/crashlytics/a;-><init>(Lcom/google/firebase/crashlytics/d;)V

    .line 89
    new-instance v10, Lcom/google/firebase/crashlytics/b;

    .line 91
    invoke-direct {v10, v3}, Lcom/google/firebase/crashlytics/b;-><init>(Lcom/google/firebase/crashlytics/d;)V

    .line 94
    move-object v5, p0

    .line 95
    move-object v6, v2

    .line 96
    move-object v8, v7

    .line 97
    move-object v7, v1

    .line 98
    invoke-direct/range {v4 .. v14}, Lcom/google/firebase/crashlytics/internal/common/t;-><init>(Lcom/google/firebase/g;Lcom/google/firebase/crashlytics/internal/common/f0;Lcom/google/firebase/crashlytics/internal/a;Lcom/google/firebase/crashlytics/internal/common/a0;Lf6/b;Lcom/google/firebase/crashlytics/internal/analytics/a;Lcom/google/firebase/crashlytics/internal/persistence/g;Ljava/util/concurrent/ExecutorService;Lcom/google/firebase/crashlytics/internal/common/o;Lcom/google/firebase/crashlytics/internal/l;)V

    .line 101
    move-object v1, v6

    .line 102
    move-object v7, v8

    .line 103
    move-object v8, v4

    .line 104
    invoke-virtual {p0}, Lcom/google/firebase/g;->s()Lcom/google/firebase/p;

    .line 107
    move-result-object p0

    .line 108
    invoke-virtual {p0}, Lcom/google/firebase/p;->j()Ljava/lang/String;

    .line 111
    move-result-object v2

    .line 112
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/k;->n(Landroid/content/Context;)Ljava/lang/String;

    .line 115
    move-result-object v3

    .line 116
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/k;->j(Landroid/content/Context;)Ljava/util/List;

    .line 119
    move-result-object v4

    .line 120
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 123
    move-result-object p0

    .line 124
    new-instance v5, Ljava/lang/StringBuilder;

    .line 126
    const-string v6, "Mapping file ID is: "

    .line 128
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 131
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 137
    move-result-object v5

    .line 138
    invoke-virtual {p0, v5}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 141
    move-object p0, v4

    .line 142
    check-cast p0, Ljava/util/ArrayList;

    .line 144
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 147
    move-result v5

    .line 148
    const/4 v6, 0x0

    .line 149
    :goto_0
    if-ge v6, v5, :cond_0

    .line 151
    invoke-virtual {p0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 154
    move-result-object v9

    .line 155
    add-int/lit8 v6, v6, 0x1

    .line 157
    check-cast v9, Lcom/google/firebase/crashlytics/internal/common/g;

    .line 159
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 162
    move-result-object v10

    .line 163
    invoke-virtual {v9}, Lcom/google/firebase/crashlytics/internal/common/g;->c()Ljava/lang/String;

    .line 166
    move-result-object v12

    .line 167
    invoke-virtual {v9}, Lcom/google/firebase/crashlytics/internal/common/g;->a()Ljava/lang/String;

    .line 170
    move-result-object v13

    .line 171
    invoke-virtual {v9}, Lcom/google/firebase/crashlytics/internal/common/g;->b()Ljava/lang/String;

    .line 174
    move-result-object v9

    .line 175
    filled-new-array {v12, v13, v9}, [Ljava/lang/Object;

    .line 178
    move-result-object v9

    .line 179
    const-string v12, "Build id for %s on %s: %s"

    .line 181
    invoke-static {v12, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    move-result-object v9

    .line 185
    invoke-virtual {v10, v9}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 188
    goto :goto_0

    .line 189
    :cond_0
    new-instance v5, Lcom/google/firebase/crashlytics/internal/f;

    .line 191
    invoke-direct {v5, v0}, Lcom/google/firebase/crashlytics/internal/f;-><init>(Landroid/content/Context;)V

    .line 194
    :try_start_0
    invoke-static/range {v0 .. v5}, Lcom/google/firebase/crashlytics/internal/common/b;->a(Landroid/content/Context;Lcom/google/firebase/crashlytics/internal/common/f0;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/google/firebase/crashlytics/internal/f;)Lcom/google/firebase/crashlytics/internal/common/b;

    .line 197
    move-result-object p0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 198
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 201
    move-result-object v3

    .line 202
    new-instance v4, Ljava/lang/StringBuilder;

    .line 204
    const-string v5, "Installer package name is: "

    .line 206
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 209
    iget-object v5, p0, Lcom/google/firebase/crashlytics/internal/common/b;->d:Ljava/lang/String;

    .line 211
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    move-result-object v4

    .line 218
    invoke-virtual {v3, v4}, Lcom/google/firebase/crashlytics/internal/g;->k(Ljava/lang/String;)V

    .line 221
    const-string v3, "com.google.firebase.crashlytics.startup"

    .line 223
    invoke-static {v3}, Lcom/google/firebase/crashlytics/internal/common/c0;->c(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;

    .line 226
    move-result-object v9

    .line 227
    new-instance v3, Lg6/b;

    .line 229
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 232
    iget-object v4, p0, Lcom/google/firebase/crashlytics/internal/common/b;->f:Ljava/lang/String;

    .line 234
    iget-object v5, p0, Lcom/google/firebase/crashlytics/internal/common/b;->g:Ljava/lang/String;

    .line 236
    move-object v6, v2

    .line 237
    move-object v2, v1

    .line 238
    move-object v1, v6

    .line 239
    move-object v6, v11

    .line 240
    invoke-static/range {v0 .. v7}, Lcom/google/firebase/crashlytics/internal/settings/f;->l(Landroid/content/Context;Ljava/lang/String;Lcom/google/firebase/crashlytics/internal/common/f0;Lg6/b;Ljava/lang/String;Ljava/lang/String;Lcom/google/firebase/crashlytics/internal/persistence/g;Lcom/google/firebase/crashlytics/internal/common/a0;)Lcom/google/firebase/crashlytics/internal/settings/f;

    .line 243
    move-result-object v0

    .line 244
    invoke-virtual {v0, v9}, Lcom/google/firebase/crashlytics/internal/settings/f;->p(Ljava/util/concurrent/Executor;)Lcom/google/android/gms/tasks/Task;

    .line 247
    move-result-object v1

    .line 248
    new-instance v2, Lcom/google/firebase/crashlytics/i$a;

    .line 250
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 253
    invoke-virtual {v1, v9, v2}, Lcom/google/android/gms/tasks/Task;->continueWith(Ljava/util/concurrent/Executor;Lcom/google/android/gms/tasks/Continuation;)Lcom/google/android/gms/tasks/Task;

    .line 256
    invoke-virtual {v8, p0, v0}, Lcom/google/firebase/crashlytics/internal/common/t;->t(Lcom/google/firebase/crashlytics/internal/common/b;Lcom/google/firebase/crashlytics/internal/settings/j;)Z

    .line 259
    move-result p0

    .line 260
    new-instance v1, Lcom/google/firebase/crashlytics/i$b;

    .line 262
    invoke-direct {v1, p0, v8, v0}, Lcom/google/firebase/crashlytics/i$b;-><init>(ZLcom/google/firebase/crashlytics/internal/common/t;Lcom/google/firebase/crashlytics/internal/settings/f;)V

    .line 265
    invoke-static {v9, v1}, Lcom/google/android/gms/tasks/Tasks;->call(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    .line 268
    new-instance p0, Lcom/google/firebase/crashlytics/i;

    .line 270
    invoke-direct {p0, v8}, Lcom/google/firebase/crashlytics/i;-><init>(Lcom/google/firebase/crashlytics/internal/common/t;)V

    .line 273
    return-object p0

    .line 274
    :catch_0
    move-exception v0

    .line 275
    move-object p0, v0

    .line 276
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 279
    move-result-object v0

    .line 280
    const-string v1, "Error retrieving app package info."

    .line 282
    invoke-virtual {v0, v1, p0}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 285
    const/4 p0, 0x0

    .line 286
    return-object p0
.end method


# virtual methods
.method public a()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/t;->e()Lcom/google/android/gms/tasks/Task;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/t;->f()Lcom/google/android/gms/tasks/Task;

    .line 6
    return-void
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/t;->g()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->o(Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public g(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 6
    move-result-object p1

    .line 7
    const-string v0, "A null value was passed to recordException. Ignoring."

    .line 9
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/internal/g;->m(Ljava/lang/String;)V

    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 15
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->p(Ljava/lang/Throwable;)V

    .line 18
    return-void
.end method

.method public h()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/t;->u()Lcom/google/android/gms/tasks/Task;

    .line 6
    return-void
.end method

.method public i(Ljava/lang/Boolean;)V
    .locals 1
    .param p1    # Ljava/lang/Boolean;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->v(Ljava/lang/Boolean;)V

    .line 6
    return-void
.end method

.method public j(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->v(Ljava/lang/Boolean;)V

    .line 10
    return-void
.end method

.method public k(Ljava/lang/String;D)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-static {p2, p3}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/t;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public l(Ljava/lang/String;F)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-static {p2}, Ljava/lang/Float;->toString(F)Ljava/lang/String;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/t;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public m(Ljava/lang/String;I)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/t;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public n(Ljava/lang/String;J)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/t;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public o(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/t;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public p(Ljava/lang/String;Z)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-static {p2}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/t;->w(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    return-void
.end method

.method public q(Lcom/google/firebase/crashlytics/h;)V
    .locals 1
    .param p1    # Lcom/google/firebase/crashlytics/h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    iget-object p1, p1, Lcom/google/firebase/crashlytics/h;->a:Ljava/util/Map;

    .line 5
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->x(Ljava/util/Map;)V

    .line 8
    return-void
.end method

.method public r(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/i;->a:Lcom/google/firebase/crashlytics/internal/common/t;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/t;->z(Ljava/lang/String;)V

    .line 6
    return-void
.end method
