.class final Lcom/google/android/datatransport/runtime/g$c;
.super Lcom/google/android/datatransport/runtime/y;
.source "DaggerTransportRuntimeComponent.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/datatransport/runtime/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final a:Lcom/google/android/datatransport/runtime/g$c;

.field private b:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field private c:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private d:Lwb/c;

.field private e:Lwb/c;

.field private f:Lwb/c;

.field private g:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private h:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/scheduling/persistence/n0;",
            ">;"
        }
    .end annotation
.end field

.field private i:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/g;",
            ">;"
        }
    .end annotation
.end field

.field private j:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/y;",
            ">;"
        }
    .end annotation
.end field

.field private k:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/scheduling/c;",
            ">;"
        }
    .end annotation
.end field

.field private l:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/s;",
            ">;"
        }
    .end annotation
.end field

.field private m:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/w;",
            ">;"
        }
    .end annotation
.end field

.field private n:Lwb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lwb/c<",
            "Lcom/google/android/datatransport/runtime/x;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p0, p0, Lcom/google/android/datatransport/runtime/g$c;->a:Lcom/google/android/datatransport/runtime/g$c;

    .line 3
    invoke-direct {p0, p1}, Lcom/google/android/datatransport/runtime/g$c;->c(Landroid/content/Context;)V

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Lcom/google/android/datatransport/runtime/g$a;)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0, p1}, Lcom/google/android/datatransport/runtime/g$c;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method private c(Landroid/content/Context;)V
    .locals 14

    .prologue
    .line 1
    invoke-static {}, Lcom/google/android/datatransport/runtime/m$a;->a()Lcom/google/android/datatransport/runtime/m;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/android/datatransport/runtime/dagger/internal/b;->b(Lwb/c;)Lwb/c;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/google/android/datatransport/runtime/g$c;->b:Lwb/c;

    .line 11
    invoke-static {p1}, Lcom/google/android/datatransport/runtime/dagger/internal/d;->a(Ljava/lang/Object;)Lcom/google/android/datatransport/runtime/dagger/internal/c;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->c:Lwb/c;

    .line 17
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/e;->a()Lcom/google/android/datatransport/runtime/time/e;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/f;->a()Lcom/google/android/datatransport/runtime/time/f;

    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Lcom/google/android/datatransport/runtime/backends/k;

    .line 27
    invoke-direct {v2, p1, v0, v1}, Lcom/google/android/datatransport/runtime/backends/k;-><init>(Lwb/c;Lwb/c;Lwb/c;)V

    .line 30
    iput-object v2, p0, Lcom/google/android/datatransport/runtime/g$c;->d:Lwb/c;

    .line 32
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->c:Lwb/c;

    .line 34
    new-instance v0, Lcom/google/android/datatransport/runtime/backends/m;

    .line 36
    invoke-direct {v0, p1, v2}, Lcom/google/android/datatransport/runtime/backends/m;-><init>(Lwb/c;Lwb/c;)V

    .line 39
    invoke-static {v0}, Lcom/google/android/datatransport/runtime/dagger/internal/b;->b(Lwb/c;)Lwb/c;

    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->e:Lwb/c;

    .line 45
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->c:Lwb/c;

    .line 47
    invoke-static {}, Lcom/google/android/datatransport/runtime/scheduling/persistence/g;->a()Lcom/google/android/datatransport/runtime/scheduling/persistence/g;

    .line 50
    move-result-object v0

    .line 51
    invoke-static {}, Lcom/google/android/datatransport/runtime/scheduling/persistence/i;->a()Lcom/google/android/datatransport/runtime/scheduling/persistence/i;

    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Lcom/google/android/datatransport/runtime/scheduling/persistence/x0;

    .line 57
    invoke-direct {v2, p1, v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/x0;-><init>(Lwb/c;Lwb/c;Lwb/c;)V

    .line 60
    iput-object v2, p0, Lcom/google/android/datatransport/runtime/g$c;->f:Lwb/c;

    .line 62
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->c:Lwb/c;

    .line 64
    new-instance v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/h;

    .line 66
    invoke-direct {v0, p1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/h;-><init>(Lwb/c;)V

    .line 69
    invoke-static {v0}, Lcom/google/android/datatransport/runtime/dagger/internal/b;->b(Lwb/c;)Lwb/c;

    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->g:Lwb/c;

    .line 75
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/e;->a()Lcom/google/android/datatransport/runtime/time/e;

    .line 78
    move-result-object v1

    .line 79
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/f;->a()Lcom/google/android/datatransport/runtime/time/f;

    .line 82
    move-result-object v2

    .line 83
    invoke-static {}, Lcom/google/android/datatransport/runtime/scheduling/persistence/j;->a()Lcom/google/android/datatransport/runtime/scheduling/persistence/j;

    .line 86
    move-result-object v3

    .line 87
    iget-object v4, p0, Lcom/google/android/datatransport/runtime/g$c;->f:Lwb/c;

    .line 89
    iget-object v5, p0, Lcom/google/android/datatransport/runtime/g$c;->g:Lwb/c;

    .line 91
    new-instance v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/o0;

    .line 93
    invoke-direct/range {v0 .. v5}, Lcom/google/android/datatransport/runtime/scheduling/persistence/o0;-><init>(Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;)V

    .line 96
    invoke-static {v0}, Lcom/google/android/datatransport/runtime/dagger/internal/b;->b(Lwb/c;)Lwb/c;

    .line 99
    move-result-object p1

    .line 100
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->h:Lwb/c;

    .line 102
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/e;->a()Lcom/google/android/datatransport/runtime/time/e;

    .line 105
    move-result-object p1

    .line 106
    new-instance v0, Lcom/google/android/datatransport/runtime/scheduling/g;

    .line 108
    invoke-direct {v0, p1}, Lcom/google/android/datatransport/runtime/scheduling/g;-><init>(Lwb/c;)V

    .line 111
    iput-object v0, p0, Lcom/google/android/datatransport/runtime/g$c;->i:Lwb/c;

    .line 113
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->c:Lwb/c;

    .line 115
    iget-object v1, p0, Lcom/google/android/datatransport/runtime/g$c;->h:Lwb/c;

    .line 117
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/f;->a()Lcom/google/android/datatransport/runtime/time/f;

    .line 120
    move-result-object v2

    .line 121
    new-instance v6, Lcom/google/android/datatransport/runtime/scheduling/i;

    .line 123
    invoke-direct {v6, p1, v1, v0, v2}, Lcom/google/android/datatransport/runtime/scheduling/i;-><init>(Lwb/c;Lwb/c;Lwb/c;Lwb/c;)V

    .line 126
    iput-object v6, p0, Lcom/google/android/datatransport/runtime/g$c;->j:Lwb/c;

    .line 128
    iget-object v4, p0, Lcom/google/android/datatransport/runtime/g$c;->b:Lwb/c;

    .line 130
    iget-object v5, p0, Lcom/google/android/datatransport/runtime/g$c;->e:Lwb/c;

    .line 132
    iget-object v7, p0, Lcom/google/android/datatransport/runtime/g$c;->h:Lwb/c;

    .line 134
    new-instance v3, Lcom/google/android/datatransport/runtime/scheduling/d;

    .line 136
    move-object v8, v7

    .line 137
    invoke-direct/range {v3 .. v8}, Lcom/google/android/datatransport/runtime/scheduling/d;-><init>(Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;)V

    .line 140
    iput-object v3, p0, Lcom/google/android/datatransport/runtime/g$c;->k:Lwb/c;

    .line 142
    move-object v8, v4

    .line 143
    iget-object v4, p0, Lcom/google/android/datatransport/runtime/g$c;->c:Lwb/c;

    .line 145
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/e;->a()Lcom/google/android/datatransport/runtime/time/e;

    .line 148
    move-result-object v10

    .line 149
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/f;->a()Lcom/google/android/datatransport/runtime/time/f;

    .line 152
    move-result-object v11

    .line 153
    iget-object v12, p0, Lcom/google/android/datatransport/runtime/g$c;->h:Lwb/c;

    .line 155
    new-instance v3, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/t;

    .line 157
    move-object v9, v7

    .line 158
    move-object v13, v7

    .line 159
    move-object v7, v6

    .line 160
    move-object v6, v13

    .line 161
    invoke-direct/range {v3 .. v12}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/t;-><init>(Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;)V

    .line 164
    iput-object v3, p0, Lcom/google/android/datatransport/runtime/g$c;->l:Lwb/c;

    .line 166
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->b:Lwb/c;

    .line 168
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/g$c;->j:Lwb/c;

    .line 170
    new-instance v1, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/x;

    .line 172
    invoke-direct {v1, p1, v12, v0, v12}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/x;-><init>(Lwb/c;Lwb/c;Lwb/c;Lwb/c;)V

    .line 175
    iput-object v1, p0, Lcom/google/android/datatransport/runtime/g$c;->m:Lwb/c;

    .line 177
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/e;->a()Lcom/google/android/datatransport/runtime/time/e;

    .line 180
    move-result-object v3

    .line 181
    invoke-static {}, Lcom/google/android/datatransport/runtime/time/f;->a()Lcom/google/android/datatransport/runtime/time/f;

    .line 184
    move-result-object v4

    .line 185
    iget-object v5, p0, Lcom/google/android/datatransport/runtime/g$c;->k:Lwb/c;

    .line 187
    iget-object v6, p0, Lcom/google/android/datatransport/runtime/g$c;->l:Lwb/c;

    .line 189
    iget-object v7, p0, Lcom/google/android/datatransport/runtime/g$c;->m:Lwb/c;

    .line 191
    new-instance v2, Lcom/google/android/datatransport/runtime/z;

    .line 193
    invoke-direct/range {v2 .. v7}, Lcom/google/android/datatransport/runtime/z;-><init>(Lwb/c;Lwb/c;Lwb/c;Lwb/c;Lwb/c;)V

    .line 196
    invoke-static {v2}, Lcom/google/android/datatransport/runtime/dagger/internal/b;->b(Lwb/c;)Lwb/c;

    .line 199
    move-result-object p1

    .line 200
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/g$c;->n:Lwb/c;

    .line 202
    return-void
.end method


# virtual methods
.method a()Lcom/google/android/datatransport/runtime/scheduling/persistence/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/g$c;->h:Lwb/c;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/d;

    .line 9
    return-object v0
.end method

.method b()Lcom/google/android/datatransport/runtime/x;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/g$c;->n:Lwb/c;

    .line 3
    invoke-interface {v0}, Lwb/c;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/android/datatransport/runtime/x;

    .line 9
    return-object v0
.end method
