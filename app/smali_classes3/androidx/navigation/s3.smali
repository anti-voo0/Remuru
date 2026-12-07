.class public final synthetic Landroidx/navigation/s3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/navigation/t3;

.field public final synthetic b:Landroidx/navigation/y2;

.field public final synthetic c:Landroidx/navigation/t3$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/navigation/t3;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/s3;->a:Landroidx/navigation/t3;

    .line 6
    iput-object p2, p0, Landroidx/navigation/s3;->b:Landroidx/navigation/y2;

    .line 8
    iput-object p3, p0, Landroidx/navigation/s3;->c:Landroidx/navigation/t3$a;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/s3;->a:Landroidx/navigation/t3;

    .line 3
    iget-object v1, p0, Landroidx/navigation/s3;->b:Landroidx/navigation/y2;

    .line 5
    iget-object v2, p0, Landroidx/navigation/s3;->c:Landroidx/navigation/t3$a;

    .line 7
    check-cast p1, Landroidx/navigation/p0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/navigation/t3;->b(Landroidx/navigation/t3;Landroidx/navigation/y2;Landroidx/navigation/t3$a;Landroidx/navigation/p0;)Landroidx/navigation/p0;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
