.class public final synthetic Lcom/google/android/datatransport/runtime/scheduling/persistence/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/datatransport/runtime/scheduling/persistence/n0$b;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lcom/google/android/datatransport/runtime/s;


# direct methods
.method public synthetic constructor <init>(JLcom/google/android/datatransport/runtime/s;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lcom/google/android/datatransport/runtime/scheduling/persistence/s;->a:J

    .line 6
    iput-object p3, p0, Lcom/google/android/datatransport/runtime/scheduling/persistence/s;->b:Lcom/google/android/datatransport/runtime/s;

    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/android/datatransport/runtime/scheduling/persistence/s;->a:J

    .line 3
    iget-object v2, p0, Lcom/google/android/datatransport/runtime/scheduling/persistence/s;->b:Lcom/google/android/datatransport/runtime/s;

    .line 5
    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/google/android/datatransport/runtime/scheduling/persistence/n0;->r(JLcom/google/android/datatransport/runtime/s;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/Object;

    .line 10
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method
