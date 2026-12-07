.class public final synthetic Landroidx/activity/c0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/activity/ComponentActivity$f;

.field public final synthetic b:I

.field public final synthetic c:Lb/a$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/ComponentActivity$f;ILb/a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/c0;->a:Landroidx/activity/ComponentActivity$f;

    .line 6
    iput p2, p0, Landroidx/activity/c0;->b:I

    .line 8
    iput-object p3, p0, Landroidx/activity/c0;->c:Lb/a$a;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/c0;->a:Landroidx/activity/ComponentActivity$f;

    .line 3
    iget v1, p0, Landroidx/activity/c0;->b:I

    .line 5
    iget-object v2, p0, Landroidx/activity/c0;->c:Lb/a$a;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/activity/ComponentActivity$f;->t(Landroidx/activity/ComponentActivity$f;ILb/a$a;)V

    .line 10
    return-void
.end method
