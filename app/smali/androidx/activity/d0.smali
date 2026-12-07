.class public final synthetic Landroidx/activity/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/activity/ComponentActivity$f;

.field public final synthetic b:I

.field public final synthetic c:Landroid/content/IntentSender$SendIntentException;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/ComponentActivity$f;ILandroid/content/IntentSender$SendIntentException;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/activity/d0;->a:Landroidx/activity/ComponentActivity$f;

    .line 6
    iput p2, p0, Landroidx/activity/d0;->b:I

    .line 8
    iput-object p3, p0, Landroidx/activity/d0;->c:Landroid/content/IntentSender$SendIntentException;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/d0;->a:Landroidx/activity/ComponentActivity$f;

    .line 3
    iget v1, p0, Landroidx/activity/d0;->b:I

    .line 5
    iget-object v2, p0, Landroidx/activity/d0;->c:Landroid/content/IntentSender$SendIntentException;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/activity/ComponentActivity$f;->s(Landroidx/activity/ComponentActivity$f;ILandroid/content/IntentSender$SendIntentException;)V

    .line 10
    return-void
.end method
