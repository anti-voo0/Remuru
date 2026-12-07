.class abstract Lcom/google/android/datatransport/runtime/scheduling/persistence/e;
.super Ljava/lang/Object;
.source "EventStoreConfig.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;
    }
.end annotation

.annotation build Lr5/c;
.end annotation


# static fields
.field private static final a:J = 0xa00000L

.field private static final b:I = 0xc8

.field private static final c:I = 0x2710

.field private static final d:J = 0x240c8400L

.field private static final e:I = 0x14000

.field static final f:Lcom/google/android/datatransport/runtime/scheduling/persistence/e;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-wide/32 v1, 0xa00000

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->f(J)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 12
    const/16 v1, 0xc8

    .line 14
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->d(I)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 17
    const/16 v1, 0x2710

    .line 19
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->b(I)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 22
    const-wide/32 v1, 0x240c8400

    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->c(J)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 28
    const v1, 0x14000

    .line 31
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->e(I)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 34
    invoke-virtual {v0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->a()Lcom/google/android/datatransport/runtime/scheduling/persistence/e;

    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/e;->f:Lcom/google/android/datatransport/runtime/scheduling/persistence/e;

    .line 40
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a()Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object v0
.end method


# virtual methods
.method abstract b()I
.end method

.method abstract c()J
.end method

.method abstract d()I
.end method

.method abstract e()I
.end method

.method abstract f()J
.end method

.method g()Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/e;->f()J

    .line 9
    move-result-wide v1

    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->f(J)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 13
    invoke-virtual {p0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/e;->d()I

    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->d(I)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 20
    invoke-virtual {p0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/e;->b()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->b(I)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 27
    invoke-virtual {p0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/e;->c()J

    .line 30
    move-result-wide v1

    .line 31
    invoke-virtual {v0, v1, v2}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->c(J)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 34
    invoke-virtual {p0}, Lcom/google/android/datatransport/runtime/scheduling/persistence/e;->e()I

    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/a$b;->e(I)Lcom/google/android/datatransport/runtime/scheduling/persistence/e$a;

    .line 41
    return-object v0
.end method
