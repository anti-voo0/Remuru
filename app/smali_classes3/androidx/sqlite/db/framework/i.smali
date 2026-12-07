.class public final synthetic Landroidx/sqlite/db/framework/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/database/DatabaseErrorHandler;


# instance fields
.field public final synthetic a:Lv3/e$a;

.field public final synthetic b:Landroidx/sqlite/db/framework/h$b;


# direct methods
.method public synthetic constructor <init>(Lv3/e$a;Landroidx/sqlite/db/framework/h$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/sqlite/db/framework/i;->a:Lv3/e$a;

    .line 6
    iput-object p2, p0, Landroidx/sqlite/db/framework/i;->b:Landroidx/sqlite/db/framework/h$b;

    .line 8
    return-void
.end method


# virtual methods
.method public final onCorruption(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/sqlite/db/framework/i;->a:Lv3/e$a;

    .line 3
    iget-object v1, p0, Landroidx/sqlite/db/framework/i;->b:Landroidx/sqlite/db/framework/h$b;

    .line 5
    invoke-static {v0, v1, p1}, Landroidx/sqlite/db/framework/h$c;->a(Lv3/e$a;Landroidx/sqlite/db/framework/h$b;Landroid/database/sqlite/SQLiteDatabase;)V

    .line 8
    return-void
.end method
